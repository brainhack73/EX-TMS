import { defineStore } from 'pinia'

export const useBoardStore = defineStore('board', {
  state: () => ({
    posts: [],
    nextId: 1,
  }),

  actions: {
    addPost(post) {
      this.posts.push({ ...post, id: this.nextId++ })
    },

    deletePost(id) {
      this.posts = this.posts.filter((post) => post.id !== id)
    },
  },
})
