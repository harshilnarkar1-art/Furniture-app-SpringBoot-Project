import React, { useCallback, useEffect, useMemo, useState } from "react";
import {
  BrowserRouter,
  Routes,
  Route,
  Link,
  useNavigate,
} from "react-router-dom";
import {
  addToCart,
  fetchCart,
  fetchProducts,
  getProductImageUrl,
  createProduct,
  deleteProduct,
  uploadProductImage,
  login,
  register,
} from "./api";

const AUTH_KEY = "furnitureapp_auth";

const StatusBanner = ({ status }) => {
  if (!status?.message) return null;
  const tone = status.type === "error" ? "alert-error" : "alert-success";
  return <div className={`alert ${tone}`}>{status.message}</div>;
};

const Navigation = ({ auth, onLogout }) => {
  return (
    <header className="header">
      <div className="header-content">
        <div className="brand">Furniture Store</div>
        <nav className="nav">
          <Link to="/">Home</Link>
          <Link to="/cart">Cart</Link>
          {auth && <Link to="/admin/products">Manage products</Link>}
          {auth ? (
            <>
              <span className="pill">
                Signed in as <strong>{auth.user.firstName}</strong>
              </span>
              <button className="btn-secondary" onClick={onLogout}>
                Logout
              </button>
            </>
          ) : (
            <>
              <Link to="/login">Login</Link>
              <Link to="/register">Register</Link>
            </>
          )}
        </nav>
      </div>
    </header>
  );
};

const ProductCard = ({ product, onAdd }) => {
  const imageSrc = product.productImage
    ? getProductImageUrl(product.id)
    : "https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?auto=format&fit=crop&w=500&q=60";
  return (
    <div className="card">
      <img src={imageSrc} alt={product.name} className="product-image" />
      <div className="product-meta">
        <strong>{product.name}</strong>
        <span className="badge">Rs. {product.price}</span>
      </div>
      <button className="btn-primary" onClick={() => onAdd(product.id)}>
        Add to cart
      </button>
    </div>
  );
};

const HomePage = ({ products, loading, onAdd, auth }) => {
  return (
    <div className="page">
      <div className="hero">
        <div>
          <h2>Discover furniture you love</h2>
          <p className="text-muted">
            Browse curated items and add them to your cart in one click.
          </p>
        </div>
        <div className="hero-actions">
          {auth ? (
            <span className="pill">Welcome back, {auth.user.firstName}</span>
          ) : (
            <>
              <Link className="btn-secondary" to="/login">
                Login
              </Link>
              <Link className="btn-primary" to="/register">
                Create account
              </Link>
            </>
          )}
        </div>
      </div>
      {loading ? (
        <div className="products-empty">Loading products...</div>
      ) : products.length === 0 ? (
        <div className="products-empty">No products found.</div>
      ) : (
        <div className="grid">
          {products.map((p) => (
            <ProductCard key={p.id} product={p} onAdd={onAdd} />
          ))}
        </div>
      )}
    </div>
  );
};

const LoginPage = ({ onLogin }) => {
  const navigate = useNavigate();
  const [form, setForm] = useState({ email: "", password: "" });
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSubmitting(true);
    setError("");
    try {
      await onLogin(form.email, form.password);
      navigate("/");
    } catch (err) {
      setError(err.message);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="page">
      <div className="card">
        <h2>Login</h2>
        {error && <div className="alert alert-error">{error}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Email</label>
            <input
              className="input"
              type="email"
              value={form.email}
              onChange={(e) => setForm({ ...form, email: e.target.value })}
              placeholder="Enter Your Email example@mail.com"
              required
            />
          </div>
          <div className="form-group">
            <label>Password</label>
            <input
              className="input"
              type="password"
              value={form.password}
              onChange={(e) => setForm({ ...form, password: e.target.value })}
              placeholder="Enter Your Password"
              required
            />
          </div>
          <button
            className="btn-primary"
            type="submit"
            disabled={submitting}
          >
            {submitting ? "Signing in..." : "Login"}
          </button>
        </form>
      </div>
    </div>
  );
};

const RegisterPage = ({ onRegister }) => {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    firstName: "",
    lastName: "",
    email: "",
    password: "",
    confirmPassword: "",
  });
  const [error, setError] = useState("");
  const [submitting, setSubmitting] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setSubmitting(true);
    try {
      await onRegister(form);
      navigate("/");
    } catch (err) {
      setError(err.message);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="page">
      <div className="card">
        <h2>Create account</h2>
        {error && <div className="alert alert-error">{error}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>First name</label>
            <input
              className="input"
              value={form.firstName}
              onChange={(e) => setForm({ ...form, firstName: e.target.value })}
              placeholder="Enter Your First Name "
              required
            />
          </div>
          <div className="form-group">
            <label>Last name</label>
            <input
              className="input"
              value={form.lastName}
              onChange={(e) => setForm({ ...form, lastName: e.target.value })}
              placeholder="Enter Your Last Name"
              required
            />
          </div>
          <div className="form-group">
            <label>Email</label>
            <input
              className="input"
              type="email"
              value={form.email}
              onChange={(e) => setForm({ ...form, email: e.target.value })}
               placeholder="Enter Your Email example@mail.com"
              required
            />
          </div>
          <div className="form-group">
            <label>Password</label>
            <input
              className="input"
              type="password"
              value={form.password}
              onChange={(e) => setForm({ ...form, password: e.target.value })}
              placeholder="Enter Your Password"
              required
            />
          </div>
          <div className="form-group">
            <label>Confirm password</label>
            <input
              className="input"
              type="password"
              value={form.confirmPassword}
              placeholder="Enter Your Confirm Password"
              onChange={(e) =>
                setForm({ ...form, confirmPassword: e.target.value })
              }
              required
            />
          </div>
          <button
            className="btn-primary"
            type="submit"
            disabled={submitting}
          >
            {submitting ? "Creating account..." : "Register"}
          </button>
        </form>
      </div>
    </div>
  );
};

const CartPage = ({ auth, cart, loading, onRefresh }) => {
  useEffect(() => {
    onRefresh();
  }, [onRefresh]);

  const total = useMemo(
    () => cart.reduce((sum, item) => sum + (item.price || 0), 0),
    [cart]
  );

  return (
    <div className="page">
      <h2>Your cart</h2>
      {!auth && (
        <div className="alert alert-error">
          Please login to view your cart.
        </div>
      )}
      {auth && (
        <>
          {loading ? (
            <div className="products-empty">Loading cart...</div>
          ) : cart.length === 0 ? (
            <div className="products-empty">Cart is empty.</div>
          ) : (
            <div className="cart-list">
              {cart.map((item) => (
                <div key={`${item.id}-${item.name}`} className="cart-row">
                  <div>
                    <strong>{item.name}</strong>
                    <div className="text-muted">Product #{item.id}</div>
                  </div>
                  <span>Rs. {item.price}</span>
                </div>
              ))}
            </div>
          )}
          {cart.length > 0 && (
            <div className="cart-summary">Total: Rs. {total}</div>
          )}
        </>
      )}
    </div>
  );
};

const AdminProductsPage = ({
  auth,
  products,
  loading,
  onRefresh,
  onCreate,
  onDelete,
}) => {
  const [form, setForm] = useState({ name: "", price: "" });
  const [file, setFile] = useState(null);
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    onRefresh();
  }, [onRefresh]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.name || !form.price) return;
    setSubmitting(true);
    try {
      await onCreate({
        name: form.name.trim(),
        price: parseInt(form.price, 10) || 0,
        imageFile: file,
      });
      setForm({ name: "", price: "" });
      setFile(null);
    } finally {
      setSubmitting(false);
    }
  };

  if (!auth) {
    return (
      <div className="page">
        <div className="alert alert-error">Login required to manage items.</div>
      </div>
    );
  }

  return (
    <div className="page">
      <h2>Product management</h2>
      <div className="card">
        <form className="form-grid" onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Name</label>
            <input
              className="input"
              value={form.name}
              onChange={(e) => setForm({ ...form, name: e.target.value })}
              placeholder="Enter Product Name "
              required
            />
          </div>
          <div className="form-group">
            <label>Price</label>
            <input
              className="input"
              type="number"
              min="0"
              value={form.price}
              onChange={(e) => setForm({ ...form, price: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Image (optional)</label>
            <input
              className="input"
              type="file"
              accept="image/*"
              onChange={(e) => setFile(e.target.files?.[0] || null)}
            />
          </div>
          <div className="form-actions">
            <button className="btn-primary" type="submit" disabled={submitting}>
              {submitting ? "Saving..." : "Add product"}
            </button>
          </div>
        </form>
      </div>

      <div className="card">
        <div className="admin-table">
          <div className="admin-header">
            <span>Existing products</span>
            <button className="btn-secondary" onClick={onRefresh} disabled={loading}>
              Refresh
            </button>
          </div>
          {loading ? (
            <div className="products-empty">Loading products...</div>
          ) : products.length === 0 ? (
            <div className="products-empty">No products added yet.</div>
          ) : (
            <div className="table">
              {products.map((p) => (
                <div key={p.id} className="table-row">
                  <div>
                    <strong>{p.name}</strong>
                    <div className="text-muted">#{p.id}</div>
                  </div>
                  <div className="table-actions">
                    <span className="badge">Rs. {p.price}</span>
                    <button
                      className="btn-secondary"
                      onClick={() => onDelete(p.id)}
                    >
                      Delete
                    </button>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

function App() {
  const [products, setProducts] = useState([]);
  const [productsLoading, setProductsLoading] = useState(true);
  const [cart, setCart] = useState([]);
  const [cartLoading, setCartLoading] = useState(false);
  const [status, setStatus] = useState({ type: null, message: "" });
  const [auth, setAuth] = useState(() => {
    const stored = localStorage.getItem(AUTH_KEY);
    return stored ? JSON.parse(stored) : null;
  });

  const loadProducts = useCallback(async () => {
    try {
      setProductsLoading(true);
      const data = await fetchProducts();
      setProducts(data);
    } catch (err) {
      setStatus({ type: "error", message: err.message });
    } finally {
      setProductsLoading(false);
    }
  }, []);

  useEffect(() => {
    loadProducts();
  }, [loadProducts]);

  const refreshCart = useCallback(async () => {
    if (!auth?.user?.id) {
      setCart([]);
      return;
    }
    try {
      setCartLoading(true);
      const data = await fetchCart(auth.user.id, auth.token);
      setCart(data);
    } catch (err) {
      setStatus({ type: "error", message: err.message });
    } finally {
      setCartLoading(false);
    }
  }, [auth]);

  useEffect(() => {
    refreshCart();
  }, [refreshCart]);

  const handleLogin = async (email, password) => {
    const res = await login(email, password);
    const nextAuth = { token: res.token, user: res.userDto };
    setAuth(nextAuth);
    localStorage.setItem(AUTH_KEY, JSON.stringify(nextAuth));
    setStatus({ type: "success", message: "Logged in successfully." });
    await refreshCart();
  };

  const handleRegister = async (payload) => {
    await register(payload);
    setStatus({ type: "success", message: "Account created. Logging in..." });
    await handleLogin(payload.email, payload.password);
  };

  const handleLogout = () => {
    setAuth(null);
    localStorage.removeItem(AUTH_KEY);
    setCart([]);
    setStatus({ type: "success", message: "Logged out." });
  };

  const handleAddToCart = async (productId) => {
    if (!auth) {
      setStatus({ type: "error", message: "Please login to add items." });
      return;
    }
    try {
      await addToCart(auth.user.id, productId, auth.token);
      setStatus({ type: "success", message: "Added to cart." });
      await refreshCart();
    } catch (err) {
      setStatus({ type: "error", message: err.message });
    }
  };

  const handleCreateProduct = async ({ name, price, imageFile }) => {
    try {
      const created = await createProduct({ name, price }, auth?.token);
      if (imageFile && created?.id) {
        await uploadProductImage(created.id, imageFile, auth?.token);
      }
      setStatus({ type: "success", message: "Product saved." });
      await loadProducts();
    } catch (err) {
      setStatus({ type: "error", message: err.message });
      throw err;
    }
  };

  const handleDeleteProduct = async (productId) => {
    try {
      await deleteProduct(productId, auth?.token);
      setStatus({ type: "success", message: "Product deleted." });
      await loadProducts();
    } catch (err) {
      setStatus({ type: "error", message: err.message });
    }
  };

  return (
    <BrowserRouter>
      <Navigation auth={auth} onLogout={handleLogout} />
      <StatusBanner status={status} />
      <Routes>
        <Route
          path="/"
          element={
            <HomePage
              products={products}
              loading={productsLoading}
              onAdd={handleAddToCart}
              auth={auth}
            />
          }
        />
        <Route path="/login" element={<LoginPage onLogin={handleLogin} />} />
        <Route
          path="/register"
          element={<RegisterPage onRegister={handleRegister} />}
        />
        <Route
          path="/cart"
          element={
            <CartPage
              auth={auth}
              cart={cart}
              loading={cartLoading}
              onRefresh={refreshCart}
            />
          }
        />
        <Route
          path="/admin/products"
          element={
            <AdminProductsPage
              auth={auth}
              products={products}
              loading={productsLoading}
              onRefresh={loadProducts}
              onCreate={handleCreateProduct}
              onDelete={handleDeleteProduct}
            />
          }
        />
        <Route path="*" element={<div className="page">Page not found</div>} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;

