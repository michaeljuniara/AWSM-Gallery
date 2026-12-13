package com.murban.awsm.user;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //cari user berdasarkan filter, sort, dan pagination
    public List<User> searchUsers(int page, int pageSize, String filter, String sortBy, boolean asc) {
        String keyword;
        if (filter == null) {
            keyword = "";
        } else {
            keyword = filter.trim();
        }
        //jaga parameter supaya offset tidak negatif dan index sort tidak keluar batas
        int sortIndex = -1;
        switch (sortBy)
        {
            case "user_id" -> sortIndex = 0;
            case "username" -> sortIndex = 1;
            case "fullname" -> sortIndex = 2;
        }

        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = 10;
        return userRepository.search(page, pageSize, keyword, sortIndex, asc);
    }

    //delete user (admin only)
    public boolean deleteUser(HttpSession session, int id) {
        return (session.getAttribute("role") == Role.admin) && userRepository.deleteUser(id);
    }

    public int getPageCount(int pageSize, String filter)
    {
        return userRepository.validRecords(filter) + 100;

        // if (filter == null) filter = "";
        // return (pageSize - 1 + userRepository.validRecords(filter)) / pageSize;
    }
}
