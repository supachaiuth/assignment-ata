const { test } = require('../fixtures/my-test-fixtures')
const { generateUser } = require('../src/data/userData')
const { assertValidationErrorResponse } = require('../src/helpers/helpers')

test('TC06: Create user with invalid gender returns 422', async ({ userApi }) => {
  const invalidData = await test.step('Arrange: สร้างข้อมูล user ที่ gender ผิด format', () => ({ ...generateUser(), gender: 'unknown' }))
  const response = await test.step('Act: ยิง POST /users', () => userApi.createUser(invalidData))
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertValidationErrorResponse(response))
})
