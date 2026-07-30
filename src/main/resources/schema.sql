-- =================================================
--view_in database schema
-- =================================================

DROP TABLE IF EXISTS status_history;
DROP TABLE IF EXISTS candidates;
DROP TABLE IF EXISTS  admins;


-- ================================================
-- ADMINS
-- ================================================

CREATE TABLE admins(
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	full_name VARCHAR(100) NOT NULL,
	phone_number VARCHAR(15) NOT NULL UNIQUE,
	email VARCHAR(100) NOT NULL UNIQUE,
	password VARCHAR(225) NOT NULL,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- =================================================
-- CANDIDATES
-- =================================================

CREATE TABLE candidates(
	ID BIGINT AUTO_INCREMENT PRIMARY KEY,
	full_name VARCHAR(100) NOT NULL,
	email VARCHAR(100) NOT NULL,
	phone_number VARCHAR(15) NOT NULL,
	qualification VARCHAR(100),
	need ENUM('COURSE','JOB') NOT NULL,
	experience ENUM('FRESHER','EXPERIENCED','STUDENT'),
	current_ctc DECIMAL (10,2),
	reference_name VARCHAR(100),
	reference_phone VARCHAR(15),
	status ENUM('DISCUSSION_COMPLETED',
				'FEES_PAID',
				'JOB_PLACED',
				'REJECTED') DEFAULT 'DISCUSSION_COMPLETED',
	created_by BIGINT,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	updated_by BIGINT,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
	CONSTRAINT fk_candidate_createdby
	FOREIGN KEY(created_by)
	REFERENCES admins(id),
	
	CONSTRAINT fk_candidate_updatedby
	FOREIGN KEY(updated_by)
	REFERENCES admins(id)	
);

-- ========================================================
-- STATUS_HISTORY
-- ========================================================

CREATE TABLE status_history (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    candidate_id BIGINT NOT NULL,

    old_status VARCHAR(50),

    new_status VARCHAR(50),

    remarks VARCHAR(255),

    updated_by BIGINT,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_history_candidate
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_history_admin
        FOREIGN KEY (updated_by)
        REFERENCES admins(id)

);

-- ==========================================================
-- INDEXES
-- ==========================================================

CREATE INDEX idx_candidate_name
on candidates(full_name);

CREATE INDEX idx_candidate_email
on candidates(email);

CREATE INDEX idx_candidate_phone
ON candidates(phone_number);

CREATE INDEX idx_candidate_status
ON candidates(status);

CREATE INDEX idx_candidate_need
ON candidates(need);

CREATE INDEX idx_candidate_experience
ON candidates(experience);

CREATE INDEX idx_history_candidate
ON status_history(candidate_id);