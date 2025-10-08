'use client';

import { useState } from 'react';

export default function CaseTrackerPage() {
  const [caseId, setCaseId] = useState('');
  const [showDemo, setShowDemo] = useState(false);
  
  // Mock data for demonstration
  const demoCase = {
    id: 'CIVIL-2023-45678',
    title: 'Property Dispute Resolution',
    court: 'District Court, Jaipur',
    filingDate: '2023-05-15',
    status: 'In Progress',
    nextHearing: '2023-11-28',
    parties: {
      plaintiff: 'Ramesh Kumar',
      defendant: 'Suresh Agarwal'
    },
    updates: [
      { date: '2023-10-15', description: 'Evidence submission completed' },
      { date: '2023-09-20', description: 'Witness testimony recorded' },
      { date: '2023-08-05', description: 'Initial hearing conducted' },
      { date: '2023-05-15', description: 'Case filed' }
    ],
    documents: [
      { name: 'Property Deed', date: '2023-05-15', status: 'Verified' },
      { name: 'Survey Report', date: '2023-06-10', status: 'Verified' },
      { name: 'Witness Statements', date: '2023-09-20', status: 'Verified' }
    ]
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (caseId.trim() === '') {
      alert('Please enter a case ID');
      return;
    }
    
    // In a real application, this would fetch case data from the backend
    setShowDemo(true);
  };

  const handleDemoView = () => {
    setCaseId('CIVIL-2023-45678');
    setShowDemo(true);
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-6 text-center">Case Tracker</h1>
      
      <div className="bg-white shadow-md rounded-lg p-6 mb-8">
        <h2 className="text-xl font-semibold mb-4">Track Your Case</h2>
        <p className="mb-6 text-gray-600">
          Enter your case ID to get real-time updates on your legal proceedings.
        </p>
        
        <form onSubmit={handleSubmit} className="mb-4">
          <div className="flex flex-col md:flex-row gap-4">
            <div className="flex-1">
              <label htmlFor="caseId" className="block text-sm font-medium text-gray-700 mb-1">
                Case ID
              </label>
              <input
                type="text"
                id="caseId"
                value={caseId}
                onChange={(e) => setCaseId(e.target.value)}
                placeholder="e.g., CIVIL-2023-45678"
                className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
              />
            </div>
            
            <div className="self-end">
              <button
                type="submit"
                className="w-full md:w-auto px-4 py-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
              >
                Track Case
              </button>
            </div>
          </div>
        </form>
        
        <div className="text-center">
          <button
            onClick={handleDemoView}
            className="text-blue-600 hover:text-blue-800 text-sm font-medium"
          >
            View Demo Case
          </button>
        </div>
      </div>
      
      {showDemo && (
        <div className="bg-white shadow-md rounded-lg overflow-hidden">
          <div className="bg-blue-600 text-white px-6 py-4">
            <div className="flex justify-between items-center">
              <h3 className="text-xl font-semibold">{demoCase.title}</h3>
              <span className="bg-blue-700 px-3 py-1 rounded-full text-sm">
                {demoCase.status}
              </span>
            </div>
            <p className="text-blue-100 mt-1">Case ID: {demoCase.id}</p>
          </div>
          
          <div className="p-6">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
              <div>
                <h4 className="font-medium text-gray-700 mb-2">Case Details</h4>
                <div className="bg-gray-50 rounded-md p-4 space-y-2">
                  <div className="flex justify-between">
                    <span className="text-gray-600">Court:</span>
                    <span className="font-medium">{demoCase.court}</span>
                  </div>
                  <div className="flex justify-between">
                    <span className="text-gray-600">Filing Date:</span>
                    <span className="font-medium">{demoCase.filingDate}</span>
                  </div>
                  <div className="flex justify-between">
                    <span className="text-gray-600">Next Hearing:</span>
                    <span className="font-medium text-red-600">{demoCase.nextHearing}</span>
                  </div>
                </div>
              </div>
              
              <div>
                <h4 className="font-medium text-gray-700 mb-2">Parties</h4>
                <div className="bg-gray-50 rounded-md p-4 space-y-2">
                  <div className="flex justify-between">
                    <span className="text-gray-600">Plaintiff:</span>
                    <span className="font-medium">{demoCase.parties.plaintiff}</span>
                  </div>
                  <div className="flex justify-between">
                    <span className="text-gray-600">Defendant:</span>
                    <span className="font-medium">{demoCase.parties.defendant}</span>
                  </div>
                </div>
              </div>
            </div>
            
            <div className="mb-6">
              <h4 className="font-medium text-gray-700 mb-2">Case Timeline</h4>
              <div className="relative">
                <div className="absolute left-4 top-0 h-full w-0.5 bg-gray-200"></div>
                <div className="space-y-6">
                  {demoCase.updates.map((update, index) => (
                    <div key={index} className="relative pl-10">
                      <div className="absolute left-0 top-1.5 h-7 w-7 rounded-full bg-blue-600 flex items-center justify-center">
                        <svg className="h-4 w-4 text-white" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M5 13l4 4L19 7" />
                        </svg>
                      </div>
                      <div>
                        <p className="text-sm text-gray-500">{update.date}</p>
                        <p className="font-medium">{update.description}</p>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            </div>
            
            <div>
              <h4 className="font-medium text-gray-700 mb-2">Documents</h4>
              <div className="bg-gray-50 rounded-md overflow-hidden">
                <table className="min-w-full divide-y divide-gray-200">
                  <thead className="bg-gray-100">
                    <tr>
                      <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Document
                      </th>
                      <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Date
                      </th>
                      <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Status
                      </th>
                      <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Action
                      </th>
                    </tr>
                  </thead>
                  <tbody className="bg-white divide-y divide-gray-200">
                    {demoCase.documents.map((doc, index) => (
                      <tr key={index}>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <div className="flex items-center">
                            <svg className="h-5 w-5 text-gray-400 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                            </svg>
                            <span>{doc.name}</span>
                          </div>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                          {doc.date}
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap">
                          <span className="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800">
                            {doc.status}
                          </span>
                        </td>
                        <td className="px-6 py-4 whitespace-nowrap text-sm text-blue-600 hover:text-blue-800">
                          <button>View</button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}