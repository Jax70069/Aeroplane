async function parseJson(res) {
  const text = await res.text();
  if (!text) return null;
  try {
    return JSON.parse(text);
  } catch {
    return { error: text };
  }
}

export async function getProducts() {
  const res = await fetch('/api/products', { credentials: 'include' });
  const data = await parseJson(res);
  if (!res.ok) throw new Error(data?.error || res.statusText);
  return data;
}

export async function getCart() {
  const res = await fetch('/api/cart', { credentials: 'include' });
  const data = await parseJson(res);
  if (!res.ok) throw new Error(data?.error || res.statusText);
  return data;
}

export async function postCartAction(body) {
  const res = await fetch('/api/cart', {
    method: 'POST',
    credentials: 'include',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  });
  const data = await parseJson(res);
  if (!res.ok) throw new Error(data?.error || res.statusText);
  return data;
}

export async function checkout(email) {
  const res = await fetch('/api/checkout', {
    method: 'POST',
    credentials: 'include',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email }),
  });
  const data = await parseJson(res);
  if (!res.ok) throw new Error(data?.error || res.statusText);
  return data;
}
