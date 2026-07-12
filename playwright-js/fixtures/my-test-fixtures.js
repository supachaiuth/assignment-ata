const { test: base, expect } = require('@playwright/test')
const { UserAPI } = require('../src/api/userApi')

const test = base.extend({
  userApi: async ({ request }, use) => {
    const userApiInstance = new UserAPI(request)
    await use(userApiInstance)
  }
})

module.exports = { test, expect }
