package com.murban.awsm.picture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.util.List;
import java.util.Map;

@Controller
public class PictureController {

    @Autowired
    private PictureRepository pictureRepo;
    @Value("${app.upload.dir}")
    private String dir;

    @GetMapping("/pictures")
    public String pictures(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String filter,
            @RequestParam(defaultValue = "0") int sortById,
            @RequestParam(required = false) List<String> tags,
            Model model) {
        List<Picture> pictures = (tags != null && !tags.isEmpty())
                ? pictureRepo.searchWithTags(page, pageSize, filter, sortById, tags)
                : pictureRepo.searchWithoutTags(page, pageSize, filter, sortById);

        int pageCount = Math.max(1, (int) Math.ceil((double) pictures.size() / pageSize));

        model.addAttribute("pictures", pictures);
        model.addAttribute("page", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("pageCount", pageCount);
        return "Pictures";
    }

    @PostMapping("/pictures/update")
    public ResponseEntity<?> updatePicture(@RequestBody Map<String, Object> body) {
        int id = ((Integer) body.get("id")).intValue();
        String description = (String) body.get("description");
        List<Integer> tags = ((List<?>) body.getOrDefault("tags", List.of()))
                .stream().map(t -> ((Number) t).intValue()).toList();

        if (pictureRepo.update(id, description, tags)) {
            return ResponseEntity.ok(Map.of("success", true));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "error", "Gagal update gambar"));
    }

    @PostMapping("/pictures/delete")
    public ResponseEntity<?> deletePicture(@RequestBody Map<String, Object> body) {
        int id = ((Integer) body.get("id")).intValue();

        if (pictureRepo.deletePicture(id)) {
            return ResponseEntity.ok(Map.of("success", true, "redirect", "/pictures"));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "error", "Gagal menghapus gambar"));
    }
    @PostMapping("/pictures/upload")
    public String upload(
            @RequestParam MultipartFile file,
            @RequestParam String description,
            @RequestParam(required = false) List<Integer> tags,
            HttpSession session) {

        Integer ownerId = (Integer) session.getAttribute("user_id");
        if (ownerId == null) return "redirect:/auth";

        int pictureId = pictureRepo.uploadPicture(ownerId, description, tags);
        if (pictureId != -1) {
            try {
                File folder = new File(dir).getAbsoluteFile();
                folder.mkdirs();
                file.transferTo(new File(folder, pictureId + ""));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "redirect:/pictures";
    }
}