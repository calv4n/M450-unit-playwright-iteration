import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  // Only pick up E2E specs under /e2e to avoid Angular unit specs in /src
  testDir: './e2e',
  testMatch: '**/*.spec.ts',
  fullyParallel: true,
  reporter: 'list',
  use: {
    baseURL: 'http://localhost:4200',
    headless: true,
  },
  projects: [
    {
      name: 'chromium',
      use: { ...devices['Desktop Chrome'] },
    },
  ],
});
