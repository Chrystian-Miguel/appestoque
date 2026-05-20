import api from './api';

export const rawMaterialService = {
  getAll: async () => {
    const response = await api.get('/product/raw');
    return response.data;
  },
  
  create: async (rawMaterialDTO) => {
    const response = await api.post('/product/raw', rawMaterialDTO);
    return response.data;
  },

  update: async (id, rawMaterialDTO) => {
    const response = await api.put(`/product/raw/${id}`, rawMaterialDTO);
    return response.data;
  },

  delete: async (id, force = false) => {
    const response = await api.delete(`/product/raw/${id}?force=${force}`);
    return response.data;
  },

  search: async (findDTO) => {
    const response = await api.post('/product/raw/search', findDTO);
    return response.data;
  }
};
