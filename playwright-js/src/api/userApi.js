const GOREST_API_TOKEN = process.env.GOREST_API_TOKEN;

class UserAPI {
  constructor(request) {
    this.request = request;
  }

  async listUsers() {
    return await this.request.get("users");
  }

  async getUser(id) {
    return await this.request.get(`users/${id}`);
  }

  async createUser(data) {
    return await this.request.post("users", {
      data: data,
      headers: { Authorization: `Bearer ${GOREST_API_TOKEN}` },
    });
  }

  async updateUser(id, data) {
    return await this.request.put(`users/${id}`, {
      data: data,
      headers: { Authorization: `Bearer ${GOREST_API_TOKEN}` },
    });
  }

  async deleteUser(id) {
    return await this.request.delete(`users/${id}`, {
      headers: { Authorization: `Bearer ${GOREST_API_TOKEN}` },
    });
  }

  async deleteUserWithoutAuth(id) {
    return await this.request.delete(`users/${id}`);
  }
}

module.exports = { UserAPI };
