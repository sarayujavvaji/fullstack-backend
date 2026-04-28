package com.foodcycle.repository;

import com.foodcycle.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find a user by email address
     * @param email the email address
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if a user exists by email
     * @param email the email address
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Find all active users
     * @return list of active users
     */
    List<User> findByIsActiveTrue();

    /**
     * Count users by role
     * @param role the role name
     * @return count of users with the specified role
     */
    Long countByRole(String role);
}
