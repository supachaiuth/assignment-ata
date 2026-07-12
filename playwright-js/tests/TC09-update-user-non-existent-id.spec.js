const { test } = require('../fixtures/my-test-fixtures')
const { generateUser, NON_EXISTENT_USER_ID } = require('../src/data/userData')
const { assertUserNotFoundResponse } = require('../src/helpers/helpers')

test('TC09: Update user with non-existent id returns 404', async ({ userApi }) => {
  const updateData = await test.step('Arrange: สร้างข้อมูลใหม่สำหรับอัพเดท', () => generateUser())
  const response = await test.step('Act: ยิง PUT /users/{id ที่ไม่มีจริง}', () => userApi.updateUser(NON_EXISTENT_USER_ID, updateData))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertUserNotFoundResponse(response))
})
