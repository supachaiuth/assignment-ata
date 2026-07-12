const { test } = require('../fixtures/my-test-fixtures')
const { getExistingUserId, assertUnauthorizedResponse } = require('../src/helpers/helpers')

test('TC08: Delete user without auth token returns 401', async ({ userApi }) => {
  const userId = await test.step('Arrange: หา user id ที่มีอยู่จริง', () => getExistingUserId(userApi))
  const response = await test.step('Act: ยิง DELETE /users/{id} โดยไม่แนบ token', () => userApi.deleteUserWithoutAuth(userId))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertUnauthorizedResponse(response))
})
