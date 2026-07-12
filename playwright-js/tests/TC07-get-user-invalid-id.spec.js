const { test } = require('../fixtures/my-test-fixtures')
const { NON_EXISTENT_USER_ID } = require('../src/data/userData')
const { assertUserNotFoundResponse } = require('../src/helpers/helpers')

test('TC07: Get user with non-existent id returns 404', async ({ userApi }) => {
  const response = await test.step('Act: ยิง GET /users/{id ที่ไม่มีจริง}', () => userApi.getUser(NON_EXISTENT_USER_ID))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertUserNotFoundResponse(response))
})
