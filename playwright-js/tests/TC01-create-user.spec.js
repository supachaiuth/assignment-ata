const { test } = require('../fixtures/my-test-fixtures')
const { generateUser } = require('../src/data/userData')
const { assertCreateUserResponse } = require('../src/helpers/helpers')

test('TC01: Create user with status 201', async ({ userApi }) => {
  const userData = await test.step('Arrange: สร้างข้อมูล user แบบสุ่ม', () => generateUser())
  const response = await test.step('Act: ยิง POST /users', () => userApi.createUser(userData))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertCreateUserResponse(response, userData))
})
