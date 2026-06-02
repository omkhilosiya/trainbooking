export default class UserBookingService {
  constructor(baseUrl = '') {
    this.baseUrl = baseUrl;
  }

  async bookTicket(booking) {
    const res = await fetch(`${this.baseUrl}/api/bookings`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(booking),
    });
    return res.json();
  }

  async cancelBooking(bookingId) {
    const res = await fetch(`${this.baseUrl}/api/bookings/${bookingId}`, {
      method: 'DELETE',
    });
    return res.ok;
  }

  async getBookingsByUser(userId) {
    const res = await fetch(`${this.baseUrl}/api/users/${userId}/bookings`);
    return res.json();
  }
}
