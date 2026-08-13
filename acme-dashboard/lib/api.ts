import type { Feature, Role } from "./types";
import { ROLES } from "./types";

const roleHeaders = (role: Role): HeadersInit => ({
  Accept: "application/json",
  "X-User-Role": role,
});

export async function fetchFeatures(role: Role): Promise<Feature[]> {
  const response = await fetch("/api/v1/features", {
    headers: roleHeaders(role),
    cache: "no-store",
  });

  if (!response.ok) {
    throw new Error(`Failed to load features (${response.status})`);
  }

  return response.json() as Promise<Feature[]>;
}

export async function rollupRoles(roles: Role[]): Promise<Role | null> {
  if (roles.length === 0) {
    return null;
  }

  const response = await fetch("/api/v1/rollup", {
    method: "POST",
    headers: {
      Accept: "application/json",
      "Content-Type": "application/json",
    },
    body: JSON.stringify(roles),
    cache: "no-store",
  });

  if (response.status === 404) {
    return null;
  }

  if (!response.ok) {
    throw new Error(`Failed to roll up roles (${response.status})`);
  }

  return response.json() as Promise<Role>;
}

export function filterFeatures(features: Feature[], query: string): Feature[] {
  const normalized = query.trim().toLowerCase();
  if (!normalized) {
    return features;
  }
  return features.filter((feature) =>
    feature.name.toLowerCase().includes(normalized),
  );
}

/**
 * Pluck roles from features, then dedupe / sort / normalize
 * (canonical ROLES order: USER → ADMINISTRATOR).
 */
export function pluckNormalizedRoles(features: Feature[]): Role[] {
  const seen = new Set<Role>();
  for (const feature of features) {
    const role = normalizeRole(feature.role);
    if (role) {
      seen.add(role);
    }
  }
  return ROLES.filter((role) => seen.has(role));
}

export function normalizeRole(value: string): Role | null {
  const normalized = value.trim().toUpperCase();
  return (ROLES as readonly string[]).includes(normalized)
    ? (normalized as Role)
    : null;
}
