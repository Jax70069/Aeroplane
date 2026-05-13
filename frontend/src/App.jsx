import { useState, useEffect } from 'react';
import { NavLink, Routes, Route, Navigate, useNavigate, useLocation } from 'react-router-dom';
import * as api from './api.js';
import Login from './Login.jsx';

function Layout({ children, cartCount, userEmail, onLogout }) {
  return (
    <>
      <header className="site-header">
        <NavLink to="/" className="logo" end>
          Demo Store
        </NavLink>
        <nav>
          <NavLink to="/" end className={({ isActive }) => (isActive ? 'active' : undefined)}>
            Home
          </NavLink>
          <NavLink to="/catalog" className={({ isActive }) => (isActive ? 'active' : undefined)}>
            Shop
          </NavLink>
          <NavLink to="/cart" className={({ isActive }) => (isActive ? 'active' : undefined)}>
            Cart{cartCount > 0 ? ` (${cartCount})` : ''}
          </NavLink>
          {userEmail ? (
            <button type="button" className="btn btn-ghost btn-small" onClick={onLogout}>
              Logout
            </button>
          ) : (
            <NavLink to="/login" className={({ isActive }) => (isActive ? 'active' : undefined)}>
              Login
            </NavLink>
          )}
        </nav>
      </header>
      <main className="container">{children}</main>
      <footer className="site-footer">
        <p>React UI + Java session cart + JSON APIs under /api</p>
      </footer>
    </>
  );
}

function Home() {
  return (
    <section className="hero">
      <h1>Welcome</h1>
      <p className="lead">
        This storefront uses <strong>React</strong> (Vite) in the browser and a <strong>Java</strong> backend
        (Jakarta Servlets) for catalog, cart, and checkout APIs.
      </p>
      <NavLink className="btn btn-primary" to="/catalog">
        Browse products
      </NavLink>
    </section>
  );
}

function Catalog({ onCartUpdate }) {
  const [products, setProducts] = useState([]);
  const [err, setErr] = useState(null);

  useEffect(() => {
    api
      .getProducts()
      .then(setProducts)
      .catch((e) => setErr(e.message));
  }, []);

  async function addToCart(productId) {
    setErr(null);
    try {
      const cart = await api.postCartAction({ action: 'add', productId, quantity: 1 });
      onCartUpdate(cart);
    } catch (e) {
      setErr(e.message);
    }
  }

  if (err) return <p className="error">{err}</p>;
  if (!products.length) return <p className="muted">Loading…</p>;

  return (
    <>
      <h1>Products</h1>
      <p className="muted">Demo catalog from the Java in-memory repository.</p>
      <div className="product-grid">
        {products.map((p) => (
          <article key={p.id} className="product-card">
            <div className="product-thumb">
              <img src={p.imageUrl} alt="" />
            </div>
            <h2>{p.name}</h2>
            <p className="muted">{p.description}</p>
            <p className="price">{String(p.price)}</p>
            <button type="button" className="btn btn-primary" onClick={() => addToCart(p.id)}>
              Add to cart
            </button>
          </article>
        ))}
      </div>
    </>
  );
}

function Cart({ cart, onCartUpdate }) {
  const [err, setErr] = useState(null);

  async function updateLine(productId, quantity) {
    setErr(null);
    try {
      const next = await api.postCartAction({ action: 'update', productId, quantity: Number(quantity) });
      onCartUpdate(next);
    } catch (e) {
      setErr(e.message);
    }
  }

  async function removeLine(productId) {
    setErr(null);
    try {
      const next = await api.postCartAction({ action: 'remove', productId });
      onCartUpdate(next);
    } catch (e) {
      setErr(e.message);
    }
  }

  if (!cart) return <p>Loading…</p>;
  if (cart.empty) {
    return (
      <p>
        Your cart is empty. <NavLink to="/catalog">Continue shopping</NavLink>
      </p>
    );
  }

  return (
    <>
      <h1>Your cart</h1>
      {err && <p className="error">{err}</p>}
      <table className="cart-table">
        <thead>
          <tr>
            <th>Product</th>
            <th>Price</th>
            <th>Qty</th>
            <th>Line</th>
            <th />
          </tr>
        </thead>
        <tbody>
          {cart.items.map((line) => (
            <tr key={line.product.id}>
              <td>{line.product.name}</td>
              <td>{String(line.product.price)}</td>
              <td>
                <input
                  type="number"
                  className="qty"
                  min="0"
                  defaultValue={line.quantity}
                  key={line.quantity}
                  onBlur={(e) => updateLine(line.product.id, e.target.value)}
                />
              </td>
              <td>{String(line.lineTotal ?? line.product.price)}</td>
              <td>
                <button type="button" className="btn btn-ghost btn-small" onClick={() => removeLine(line.product.id)}>
                  Remove
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <p className="cart-total">
        <strong>Subtotal:</strong> {cart.subtotal}
      </p>
      <NavLink className="btn btn-primary" to="/checkout">
        Checkout
      </NavLink>
    </>
  );
}

function Checkout({ cart, onOrderPlaced }) {
  const navigate = useNavigate();
  const [email, setEmail] = useState('');
  const [err, setErr] = useState(null);

  if (!cart) return <p>Loading…</p>;
  if (cart.empty) {
    return <Navigate to="/catalog" replace />;
  }

  async function submit(e) {
    e.preventDefault();
    setErr(null);
    try {
      const order = await api.checkout(email);
      onOrderPlaced(order);
      navigate('/done');
    } catch (e) {
      setErr(e.message);
    }
  }

  return (
    <>
      <h1>Checkout</h1>
      {err && <p className="error">{err}</p>}
      <form className="stack-form" onSubmit={submit}>
        <label>
          Email for confirmation
          <input
            type="email"
            required
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            placeholder="you@example.com"
            autoComplete="email"
          />
        </label>
        <p className="muted">
          Order total: <strong>{cart.subtotal}</strong>
        </p>
        <button type="submit" className="btn btn-primary">
          Place order
        </button>
      </form>
    </>
  );
}

function OrderDone({ order, onContinue }) {
  const navigate = useNavigate();
  if (!order) return <Navigate to="/" replace />;
  return (
    <>
      <h1>Thank you</h1>
      <p>
        Your order <strong>{order.id}</strong> has been recorded (demo — no payment).
      </p>
      <p>
        Confirmation sent to: <strong>{order.customerEmail}</strong>
      </p>
      <p className="muted">Placed at: {order.createdAt}</p>
      <h2>Items</h2>
      <ul className="order-lines">
        {order.items.map((line) => (
          <li key={line.product.id}>
            {line.product.name} × {line.quantity} — {String(line.lineTotal ?? line.product.price)}
          </li>
        ))}
      </ul>
      <p className="cart-total">
        <strong>Total:</strong> {order.total}
      </p>
      <button
        type="button"
        className="btn btn-primary"
        onClick={() => {
          onContinue();
          navigate('/catalog');
        }}
      >
        Continue shopping
      </button>
    </>
  );
}

export default function App() {
  const [cart, setCart] = useState(null);
  const [order, setOrder] = useState(null);
  const location = useLocation();
  const [userEmail, setUserEmail] = useState(() => {
    try {
      return window.localStorage.getItem('demoUserEmail') || '';
    } catch {
      return '';
    }
  });
  const hideChrome = location.pathname === '/login';

  useEffect(() => {
    api.getCart().then(setCart).catch(() => setCart({ empty: true, items: [], subtotal: '0', itemCount: 0 }));
  }, []);

  const cartCount = cart?.itemCount ?? 0;

  function onCartUpdate(next) {
    setCart(next);
  }

  function onOrderPlaced(o) {
    setOrder(o);
    setCart({ empty: true, items: [], subtotal: '0', itemCount: 0 });
  }

  function onContinueShopping() {
    setOrder(null);
  }

  function onLogin(email) {
    setUserEmail(email);
    try {
      window.localStorage.setItem('demoUserEmail', email);
    } catch {
      // ignore
    }
  }

  function onLogout() {
    setUserEmail('');
    try {
      window.localStorage.removeItem('demoUserEmail');
    } catch {
      // ignore
    }
  }

  const routes = (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/catalog" element={<Catalog onCartUpdate={onCartUpdate} />} />
      <Route path="/cart" element={<Cart cart={cart} onCartUpdate={onCartUpdate} />} />
      <Route path="/checkout" element={<Checkout cart={cart} onOrderPlaced={onOrderPlaced} />} />
      <Route path="/done" element={<OrderDone order={order} onContinue={onContinueShopping} />} />
      <Route path="/login" element={<Login userEmail={userEmail} onLogin={onLogin} />} />
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );

  if (hideChrome) {
    return routes;
  }

  return <Layout cartCount={cartCount} userEmail={userEmail} onLogout={onLogout}>{routes}</Layout>;
}
