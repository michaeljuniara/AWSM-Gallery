package com.murban.awsm.tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.murban.awsm.user.Role;

import jakarta.servlet.http.HttpSession;

@Service
public class TagService
{
    @Autowired
    private TagRepository tagRepo;

    public List<Tag> getTags(int page, int pageSize, String filter, String sortBy, boolean asc)
    {
        if (filter == null) filter = "";
        int sortIndex = -1;
        switch (sortBy)
        {
            case "tag_id" -> sortIndex = 0;
            case "name" -> sortIndex = 1;
        }

        return tagRepo.search(page, pageSize, filter, sortIndex, asc);
    }

    public int getPageCount(int pageSize, String filter)
    {
        if (filter == null) filter = "";
        return (pageSize - 1 + tagRepo.validRecords(filter)) / pageSize;
    }

    public boolean addTag(HttpSession session, String name)
    {
        return session.getAttribute("role") == Role.admin && tagRepo.addTag(name);
    }

    public boolean deleteTag(HttpSession session, int id)
    {
        return session.getAttribute("role") == Role.admin && tagRepo.deleteTag(id);
    }
}
