require('dotenv').config({ path: '../.env' });
const { defineConfig } = require('@playwright/test');

module.exports = defineConfig({
  testDir: './tests',
  workers: 1,
  use: {
    baseURL: 'https://gorest.co.in/public/v2/',
  },
  webServer: undefined,
});
