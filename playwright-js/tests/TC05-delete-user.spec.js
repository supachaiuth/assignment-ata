const { test } = require('../fixtures/my-test-fixtures')
const { getExistingUserId, assertDeleteUserResponse } = require('../src/helpers/helpers')

test('TC05: Delete user with status 204', async ({ userApi }) => {
  const userId = await test.step('Arrange: หา user id ที่มีอยู่จริง', () => getExistingUserId(userApi))
  const response = await test.step('Act: ยิง DELETE /users/{id}', () => userApi.deleteUser(userId))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertDeleteUserResponse(response, userId))
})
