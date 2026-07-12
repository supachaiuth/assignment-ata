const { expect } = require("@playwright/test");
const { validateUserSchema } = require("../models/userModel");

async function withFailureLog(label, response, assertFn) {
  try {
    return await assertFn();
  } catch (error) {
    const body = await response.text().catch(() => '(no body)');
    console.log(`❌ FAILED: ${label} -> status=${response.status()}, body=${body}`);
    throw error;
  }
}

async function assertUserListResponse(response) {
  return withFailureLog('GET /users', response, async () => {
    expect(response.status()).toBe(200);

    const usersResponse = await response.json();
    expect(usersResponse.length).toBeGreaterThan(0);

    usersResponse.forEach((user, index) => {
      console.log(
        ` [${index + 1}] ID: ${user.id}
        Name: ${user.name}
        Email: ${user.email}
        Status: ${user.status}`
      );
    });

    console.log(`✅ GET /users PASS: Found ${usersResponse.length} users`);
    return usersResponse;
  });
}

async function assertCreateUserResponse(response, sentData) {
  return withFailureLog('POST /users', response, async () => {
    expect(response.status()).toBe(201);

    const createdUser = await response.json();
    validateUserSchema(createdUser);
    expect(createdUser.name).toBe(sentData.name);
    expect(createdUser.email).toBe(sentData.email);
    expect(createdUser.gender).toBe(sentData.gender);
    expect(createdUser.status).toBe(sentData.status);

    console.log(`✅ POST /users PASS: Created user ID ${createdUser.id} (${createdUser.name})`);
    return createdUser;
  });
}

async function assertGetUserResponse(response, userId) {
  return withFailureLog(`GET /users/${userId}`, response, async () => {
    expect(response.status()).toBe(200);

    const user = await response.json();
    validateUserSchema(user);
    expect(user.id).toBe(userId);

    console.log(`✅ GET /users/${userId} PASS: User = ${user.name}`);
    return user;
  });
}

async function assertUpdateUserResponse(response, userId, sentData) {
  return withFailureLog(`PUT /users/${userId}`, response, async () => {
    expect(response.status()).toBe(200);

    const updatedUser = await response.json();
    validateUserSchema(updatedUser);
    expect(updatedUser.id).toBe(userId);
    expect(updatedUser.name).toBe(sentData.name);
    expect(updatedUser.email).toBe(sentData.email);
    expect(updatedUser.gender).toBe(sentData.gender);
    expect(updatedUser.status).toBe(sentData.status);

    console.log(`✅ PUT /users/${userId} PASS: Updated to ${updatedUser.name}`);
    return updatedUser;
  });
}

async function assertDeleteUserResponse(response, userId) {
  return withFailureLog(`DELETE /users/${userId}`, response, async () => {
    expect(response.status()).toBe(204);
    console.log(`✅ DELETE /users/${userId} PASS: Deleted user ID ${userId}`);
  });
}

async function assertValidationErrorResponse(response) {
  return withFailureLog('POST /users (validation error)', response, async () => {
    expect(response.status()).toBe(422);

    const errors = await response.json();
    console.log(`✅ POST /users (invalid data) PASS: Got 422 -> ${JSON.stringify(errors)}`);
    return errors;
  });
}

async function assertUserNotFoundResponse(response) {
  return withFailureLog('user not found (404)', response, async () => {
    expect(response.status()).toBe(404);
    console.log(`✅ Got 404 as expected: user not found`);
  });
}

async function assertUnauthorizedResponse(response) {
  return withFailureLog('unauthorized (401)', response, async () => {
    expect(response.status()).toBe(401);
    console.log(`✅ Got 401 as expected: unauthorized`);
  });
}

async function getExistingUserId(userApi) {
  const listRes = await userApi.listUsers();
  const users = await listRes.json();
  const randomIndex = Math.floor(Math.random() * users.length);
  return users[randomIndex].id;
}

module.exports = {
  assertUserListResponse,
  assertCreateUserResponse,
  assertGetUserResponse,
  assertUpdateUserResponse,
  assertDeleteUserResponse,
  assertValidationErrorResponse,
  assertUserNotFoundResponse,
  assertUnauthorizedResponse,
  getExistingUserId,
};
