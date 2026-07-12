const { test } = require('../fixtures/my-test-fixtures')
const { assertUserListResponse } = require('../src/helpers/helpers')

test('TC02: Get users list with status 200', async ({ userApi }) => {
  const response = await test.step('Act: ยิง GET /users', () => userApi.listUsers())
  await test.step('Assert: ตรวจสอบผลลัพธ์', () => assertUserListResponse(response))
})
