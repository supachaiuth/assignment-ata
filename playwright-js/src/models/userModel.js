const { expect } = require('@playwright/test');

function validateUserSchema(user) {
  expect(typeof user.id).toBe('number');
  expect(typeof user.name).toBe('string');
  expect(typeof user.email).toBe('string');
  expect(['male', 'female']).toContain(user.gender);
  expect(['active', 'inactive']).toContain(user.status);
}

module.exports = { validateUserSchema };
