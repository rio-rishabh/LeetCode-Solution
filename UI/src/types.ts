export type Department = 'Engineering' | 'Design' | 'Product'

export interface Employee {
  id: number
  name: string
  role: string
  department: Department
  location: string
  status: 'Active' | 'On leave'
  joinedOn: string
}

export type ViewMode = 'table' | 'cards' | 'list'
