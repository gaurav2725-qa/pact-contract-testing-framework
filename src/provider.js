const http = require('node:http');

function createProviderServer() {
  return http.createServer((request, response) => {
    if (request.method === 'GET' && request.url === '/todos/7') {
      response.writeHead(200, { 'Content-Type': 'application/json' });
      response.end(JSON.stringify({
        id: '7',
        title: 'Review API contract',
        completed: false,
      }));
      return;
    }

    response.writeHead(404, { 'Content-Type': 'application/json' });
    response.end(JSON.stringify({ error: 'Not found' }));
  });
}

module.exports = { createProviderServer };
