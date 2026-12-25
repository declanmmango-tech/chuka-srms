package com.chuka.srms.dao.file;

import com.chuka.srms.dao.UserDAO;
import com.chuka.srms.model.User;
import com.chuka.srms.util.FileUtil;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserFileDAO implements UserDAO {
    private static final Path FILE = Paths.get("data/users.txt");

    @Override
    public void addUser(User user) throws Exception {
        FileUtil.writeLine(FILE, user.toString(), true);
    }

    @Override
    public void updateUser(User user) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            if (l.isBlank()) continue;
            User u = User.fromString(l);
            if (u.getUsername().equalsIgnoreCase(user.getUsername())) {
                out.add(user.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("User not found: " + user.getUsername());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<User> getUserByUsername(String username) throws Exception {
        return getAllUsers().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }

    @Override
    public List<User> getAllUsers() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(User::fromString)
                .collect(Collectors.toList());
    }
}