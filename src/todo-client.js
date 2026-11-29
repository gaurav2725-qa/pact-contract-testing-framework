async function getTodo(baseUrl, id) {
  const url = new URL(`/todos/${encodeURIComponent(id)}`, baseUrl);
  const response = await fetch(url, {
    headers: { Accept: 'application/json' },
  });

  if (!response.ok) {
    throw new Error(`Todo service returned HTTP ${response.status}`);
  }
  return response.json();
}

module.exports = { getTodo };
