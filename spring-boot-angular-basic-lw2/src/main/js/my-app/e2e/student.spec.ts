import { test, expect } from '@playwright/test';

test.describe('Students UI', () => {
  test('shows seeded students and can add a new one', async ({ page }) => {

    await page.goto('http://localhost:4200/');
    await page.getByRole('link', { name: /list students/i }).click();

    await expect(page.locator('table')).toContainText('Jonas');

    await page.getByRole('link', { name: /add students/i }).click();

    const uniqueName = `Playwright User ${Date.now()}`;
    await page.fill('#name', uniqueName);
    await page.fill('#email', `pw.user.${Date.now()}@tbz.ch`);
    await page.getByRole('button', { name: /submit/i }).click();

    await expect(page.locator('table')).toContainText(uniqueName);
  });
});
