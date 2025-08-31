package com.cooperfilme.system.domain.model;

import com.cooperfilme.system.domain.model.enums.RoleEnum;
import com.cooperfilme.system.utils.exceptions.BusinessException;
import lombok.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RolesDTO {
    private RoleEnum role;

    public static RolesDTO extractRoleFromContext() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getAuthorities().isEmpty()) {
            throw new BusinessException("User has no role");
        }

        String roleClaim = authentication.getAuthorities().iterator().next().getAuthority();
        if (roleClaim.startsWith("ROLE_")) {
            roleClaim = roleClaim.substring(5);
        }

        RolesDTO dto = new RolesDTO();
        dto.setRole(RoleEnum.valueOf(roleClaim));
        return dto;
    }
}
