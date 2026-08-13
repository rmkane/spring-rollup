export const ROLES = ["USER", "MODERATOR", "ADMINISTRATOR"] as const;

export type Role = (typeof ROLES)[number];

export type Feature = {
  id: string;
  name: string;
  role: Role;
};
