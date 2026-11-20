import type { Employee } from './types'

export const employees: Employee[] = [
  {
    id: 1,
    name: 'Maya Patel',
    role: 'Frontend Engineer',
    department: 'Engineering',
    location: 'Toronto',
    status: 'Active',
    joinedOn: '2023-02-14',
  },
  {
    id: 2,
    name: 'Noah Williams',
    role: 'Product Designer',
    department: 'Design',
    location: 'New York',
    status: 'Active',
    joinedOn: '2022-08-01',
  },
  {
    id: 3,
    name: 'Ava Chen',
    role: 'Product Manager',
    department: 'Product',
    location: 'Vancouver',
    status: 'On leave',
    joinedOn: '2021-11-19',
  },
  {
    id: 4,
    name: 'Liam Garcia',
    role: 'Backend Engineer',
    department: 'Engineering',
    location: 'Austin',
    status: 'Active',
    joinedOn: '2024-01-08',
  },
  {
    id: 5,
    name: 'Zara Okafor',
    role: 'UX Researcher',
    department: 'Design',
    location: 'London',
    status: 'Active',
    joinedOn: '2023-06-26',
  },
]
