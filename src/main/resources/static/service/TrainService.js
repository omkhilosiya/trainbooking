export default class TrainService {
  constructor(baseUrl = '') {
    this.baseUrl = baseUrl;
  }

  async getTrains() {
    const res = await fetch(`${this.baseUrl}/api/trains`);
    return res.json();
  }

  async getTrainById(id) {
    const res = await fetch(`${this.baseUrl}/api/trains/${id}`);
    return res.json();
  }

  async createTrain(train) {
    const res = await fetch(`${this.baseUrl}/api/trains`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(train),
    });
    return res.json();
  }
}
