const API_BASE = process.env.REACT_APP_API_BASE || "http://localhost:8080";

const buildHeaders = (token, extra = {}) => {
  const headers = {
    "Content-Type": "application/json",
    ...extra,
  };
  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }
  return headers;
};

const handleResponse = async (response) => {
  const contentType = response.headers.get("content-type") || "";
  const isJson = contentType.includes("application/json");
  const payload = isJson ? await response.json() : await response.text();

  if (!response.ok) {
    const message =
      (payload && payload.message) || payload || "Request failed unexpectedly";
    throw new Error(message);
  }
  return payload;
};

const request = async (path, options = {}) => {
  const res = await fetch(`${API_BASE}${path}`, options);
  return handleResponse(res);
};

export const fetchProducts = () => request("/products");

export const login = (email, password) =>
  request("/auth/login", {
    method: "POST",
    headers: buildHeaders(),
    body: JSON.stringify({ email, password }),
  });

export const register = (userPayload) =>
  request("/users/register", {
    method: "POST",
    headers: buildHeaders(),
    body: JSON.stringify(userPayload),
  });

export const createProduct = (productPayload, token) =>
  request("/products", {
    method: "POST",
    headers: buildHeaders(token),
    body: JSON.stringify(productPayload),
  });

export const deleteProduct = (productId, token) =>
  request(`/products/${productId}`, {
    method: "DELETE",
    headers: buildHeaders(token),
  });

export const uploadProductImage = (productId, file, token) => {
  const formData = new FormData();
  formData.append("productImage", file);
  return request(`/products/${productId}/image`, {
    method: "POST",
    headers: token ? { Authorization: `Bearer ${token}` } : {},
    body: formData,
  });
};

export const addToCart = (userId, productId, token) =>
  request(`/cart/${userId}/add-to-cart/${productId}`, {
    method: "POST",
    headers: buildHeaders(token),
  });

export const fetchCart = (userId, token) =>
  request(`/cart/${userId}/products`, {
    headers: buildHeaders(token),
  });

export const getProductImageUrl = (productId) =>
  `${API_BASE}/products/${productId}/image`;

