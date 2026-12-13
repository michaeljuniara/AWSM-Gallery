package com.murban.awsm.user;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //cek apakah user adalah admin
    public boolean isAdmin(Object sessionRole) {
        return sessionRole != null && "admin".equalsIgnoreCase(sessionRole.toString());
    }

    //cari user berdasarkan filter, sort, dan pagination
    public List<User> searchUsers(int page, int pageSize, String filter, int sortBy, boolean asc) {
        String keyword;
        if (filter == null) {
            keyword = "";
        } else {
            keyword = filter.trim();
        }
        //jaga parameter supaya offset tidak negatif dan index sort tidak keluar batas
        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = 10;
        if (sortBy < 0 || sortBy > 2) sortBy = -1;
        return userRepository.search(page, pageSize, keyword, sortBy, asc);
    }

    //delete user (admin only)
    public boolean deleteUser(int targetUserId, Object sessionRole, Integer currentUserId) {
        if (!isAdmin(sessionRole)) {
            return false;
        }
        if (currentUserId != null && currentUserId == targetUserId) {
            return false;
        }
        return userRepository.deleteUser(targetUserId);
    }
}
