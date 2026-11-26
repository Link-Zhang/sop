import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  agentRules: false,
  allowedDevOrigins: [
    "localhost",
    "linkzhang.duckdns.org",
    "ipv4-link.duckdns.org",
    "ipv6-link.duckdns.org",
    "127.0.0.1",
    "10.0.0.254",
    "172.31.0.1",
    "172.31.0.5",
    "::1",
    "fd00:ac1f:dc::1",
    "fd00:ac1f:dc::5",
  ],
  crossOrigin: "anonymous",
  experimental: {
    agentUpgrade: false,
    turbopackFileSystemCacheForBuild: false,
  },
  images: {
    unoptimized: true,
  },
  output: "export",
  reactCompiler: true,
  trailingSlash: true,
};

export default nextConfig;
