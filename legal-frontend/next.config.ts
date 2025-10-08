import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  output: 'export',
  basePath: '/legal-Assist',
  images: {
    unoptimized: true,
  },
  trailingSlash: true,
};

export default nextConfig;
