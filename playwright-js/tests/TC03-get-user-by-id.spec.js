const { test } = require('../fixtures/my-test-fixtures')
const { getExistingUserId, assertGetUserResponse } = require('../src/helpers/helpers')

test('TC03: Get user by ID with status 200', async ({ userApi }) => {
  const userId = await test.step('Arrange: หา user id ที่มีอยู่จริง', () => getExistingUserId(userApi))
  const response = await test.step('Act: ยิง GET /users/{id}', () => userApi.getUser(userId))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertGetUserResponse(response, userId))
})
