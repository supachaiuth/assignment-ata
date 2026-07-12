const { test } = require('../fixtures/my-test-fixtures')
const { generateUser } = require('../src/data/userData')
const { getExistingUserId, assertUpdateUserResponse } = require('../src/helpers/helpers')

test('TC04: Update user with status 200', async ({ userApi }) => {
  const userId = await test.step('Arrange: หา user id ที่มีอยู่จริง', () => getExistingUserId(userApi))
  const updateData = await test.step('Arrange: สร้างข้อมูลใหม่สำหรับอัพเดท', () => generateUser())
  const response = await test.step('Act: ยิง PUT /users/{id}', () => userApi.updateUser(userId, updateData))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertUpdateUserResponse(response, userId, updateData))
})
