const { test } = require('../fixtures/my-test-fixtures')
const { generateUser } = require('../src/data/userData')
const { assertValidationErrorResponse } = require('../src/helpers/helpers')

test('TC10: Create user missing required field (email) returns 422', async ({ userApi }) => {
  const invalidData = await test.step('Arrange: สร้างข้อมูล user ที่ขาด field email', () => {
    const { email, ...dataWithoutEmail } = generateUser()
    return dataWithoutEmail
  })
  const response = await test.step('Act: ยิง POST /users', () => userApi.createUser(invalidData))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertValidationErrorResponse(response))
})
