import api from './api';

export const productService = {
  getAll: async () => {
    const response = await api.get('/product');
    return response.data;
  },

  saveProduct: async (productDTO) => {
    try {
      const response = await api.post('/product', productDTO);
      return response.data;
    } catch (error) {
      console.error("Erro ao salvar produto:", error.response?.data);
      throw error;
    }
  },

  updateProduct: async (id, productDTO) => {
    const response = await api.put(`/product/${id}`, productDTO);
    return response.data;
  },

  deleteProduct: async (id) => {
    const response = await api.delete(`/product/${id}`);
    return response.data;
  },

  search: async (findDTO) => {
    const response = await api.post('/product/search', findDTO);
    return response.data;
  },

  calculateProduction: async () => {
    const response = await api.get('/product/calculate-production');
    return response.data; 
  },

  // Keeping this for compatibility with existing ProductForm, but it should probably use rawMaterialService
  getAllMaterials: async () => {
    const response = await api.get('/product/raw'); 
    return response.data;
  }
};