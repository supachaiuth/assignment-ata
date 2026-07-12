function generateUser() {
  const uniqueId = `${Date.now()}${Math.floor(Math.random() * 10000)}`;

  return {
    name: `Test User ${uniqueId}`,
    email: `test.user.${uniqueId}@example.com`,
    gender: 'male',
    status: 'active',
  };
}

const NON_EXISTENT_USER_ID = 999999999;

module.exports = { generateUser, NON_EXISTENT_USER_ID };
