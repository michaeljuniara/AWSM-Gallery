package com.murban.awsm.picture;

import com.murban.awsm.tag.Tag;
import com.murban.awsm.tag.TagRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class PictureController
{
    @Autowired
    private PictureRepository pictureRepo;

    @Autowired
    private TagRepository tagRepo;

    private boolean canModify(HttpSession session, int pictureId)
    {
        Integer userId = (Integer) session.getAttribute("user_id");
        if (userId == null) return false;

        Object role = session.getAttribute("role");
        if (role != null && role.toString().equalsIgnoreCase("ADMIN")) return true;

        Picture pic = pictureRepo.findById(pictureId);
        return pic != null && pic.getOwnerID() == userId;
    }

    @GetMapping("/pictures")
    public String pictures(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int pageSize,
        @RequestParam(defaultValue = "") String filter,
        @RequestParam(defaultValue = "0") int sortById,
        @RequestParam(required = false) List<String> tags,
        Model model
    )
    {
        List<Picture> pictures;
        if (tags != null && !tags.isEmpty()) {
            pictures = pictureRepo.searchWithTags(page, pageSize, filter, sortById, tags);
        } else {
            pictures = pictureRepo.searchWithoutTags(page, pageSize, filter, sortById);
        }

        int pageCount = (int) Math.ceil((double) pictures.size() / pageSize);
        if (pageCount < 1) pageCount = 1;

        model.addAttribute("pictures", pictures);
        model.addAttribute("allTags", tagRepo.findAll());
        model.addAttribute("selectedTags", tags);
        model.addAttribute("page", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("pageCount", pageCount);
        return "Pictures";
    }

    @GetMapping("/images/{id}")
    @ResponseBody
    public byte[] getImage(@PathVariable int id)
    {
        try {
            File file = new File("images", id + "").getAbsoluteFile();
            if (file.exists()) {
                return Files.readAllBytes(file.toPath());
            }
        } catch(Exception e) {
            System.err.println(e.getMessage());
        }
        return new byte[0];
    }

    @GetMapping("/pictures/{id}/tags")
    @ResponseBody
    public List<Tag> getPictureTags(@PathVariable int id)
    {
        return tagRepo.searchByPicture(id);
    }

    @PostMapping("/pictures/update")
    public ResponseEntity<?> updatePicture(@RequestBody Map<String, Object> body, HttpSession session)
    {
        int id = ((Number) body.get("id")).intValue();
        if (!canModify(session, id)) {
            return ResponseEntity.status(403).body(Map.of("success", false, "error", "Akses ditolak"));
        }

        String description = (String) body.get("description");
        if (description == null || description.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "error", "Deskripsi kosong"));
        }

        List<Integer> tags = new ArrayList<>();
        List<?> rawTags = (List<?>) body.get("tags");
        if (rawTags != null) {
            for (Object t : rawTags) {
                tags.add(((Number) t).intValue());
            }
        }

        if (pictureRepo.update(id, description.trim(), tags)) {
            return ResponseEntity.ok(Map.of("success", true));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "error", "Gagal update"));
    }

    @PostMapping("/pictures/delete")
    public ResponseEntity<?> deletePicture(@RequestBody Map<String, Object> body, HttpSession session)
    {
        int id = ((Number) body.get("id")).intValue();
        if (!canModify(session, id)) {
            return ResponseEntity.status(403).body(Map.of("success", false, "error", "Akses ditolak"));
        }

        if (pictureRepo.deletePicture(id)) {
            return ResponseEntity.ok(Map.of("success", true, "redirect", "/pictures"));
        }
        return ResponseEntity.badRequest().body(Map.of("success", false, "error", "Gagal hapus"));
    }

    @PostMapping("/pictures/upload")
    public String upload(
        @RequestParam MultipartFile file,
        @RequestParam String description,
        @RequestParam(required = false) List<Integer> tags,
        HttpSession session
    )
    {
        Integer ownerId = (Integer) session.getAttribute("user_id");
        if (ownerId == null) return "redirect:/auth";
        if (file.isEmpty() || description.isBlank()) return "redirect:/pictures";

        int pictureId = pictureRepo.uploadPicture(ownerId, description.trim(), tags);
        if (pictureId != -1) {
            try {
                File folder = new File("images").getAbsoluteFile();
                folder.mkdirs();
                file.transferTo(new File(folder, pictureId + ""));
            } catch(Exception e) {
                System.err.println(e.getMessage());
            }
        }
        return "redirect:/pictures";
    }
}